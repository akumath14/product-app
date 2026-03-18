const Item = ({ item }) => {
  const { name } = item;
  return (
      <li className='item'>{name}</li>
  );
};

export default Item;
